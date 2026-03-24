package NewPackage;

import java.io.File;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import org.testng.TestNG;
import org.testng.TestListenerAdapter;

public class TestScheduler {

    // 🇮🇳 IST Time Zone
    private static final ZoneId IST_ZONE = ZoneId.of("Asia/Kolkata");
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

//     Scheduled run times
    private static final LocalTime[] RUN_TIMES = {
            LocalTime.of(9, 0),
            LocalTime.of(11, 0),
            LocalTime.of(13, 0),
            LocalTime.of(15, 0),
            LocalTime.of(17, 0),
            LocalTime.of(19, 0),
            LocalTime.of(21, 0)
    };
    
//    private static final LocalTime[] RUN_TIMES = {
//          LocalTime.of(9, 0),
//          LocalTime.of(10, 0),
//          LocalTime.of(11, 0),
//          LocalTime.of(12, 0),
//          LocalTime.of(13, 0),
//          LocalTime.of(14, 0),
//          LocalTime.of(15, 0),
//          LocalTime.of(16, 0),
//          LocalTime.of(17, 0),
//          LocalTime.of(18, 0),
//          LocalTime.of(19, 0)
//  };

    private static ScheduledExecutorService scheduler;

    public static void main(String[] args) {

        // Suppress Selenium CDP warning logs
        java.util.logging.Logger.getLogger("org.openqa.selenium")
                .setLevel(java.util.logging.Level.SEVERE);

        System.out.println("🚀 Scheduler started (IST): " + nowIST());

        scheduler = Executors.newSingleThreadScheduledExecutor();

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("🛑 Scheduler stopped (IST): " + nowIST());
            scheduler.shutdown();
        }));

        // Run immediately on startup
        runTestNG();

        // Schedule future executions
        scheduleNextRun();

        // Keep JVM alive
        try {
            Thread.sleep(Long.MAX_VALUE);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Schedule the next valid execution
    private static void scheduleNextRun() {
        ZonedDateTime now = ZonedDateTime.now(IST_ZONE);
        ZonedDateTime nextRun = getNextRunTime(now);
        long delaySeconds = Duration.between(now, nextRun).getSeconds();

        System.out.println("⏳ Next execution at: "
                + nextRun.format(FORMATTER) + " IST");

        scheduler.schedule(() -> {
            runTestNG();
            scheduleNextRun(); // Schedule next run after completion
        }, delaySeconds, TimeUnit.SECONDS);
    }

    // Run TestNG suite
    private static void runTestNG() {
        try {
            System.out.println("⏰ TestNG started at (IST): " + nowIST());

            File suiteFile = new File("testng.xml");
            if (!suiteFile.exists()) {
                System.out.println("❌ testng.xml not found!");
                return;
            }

            TestNG testng = new TestNG();
            List<String> suites = new ArrayList<>();
            suites.add(suiteFile.getAbsolutePath());
            testng.setTestSuites(suites);

            TestListenerAdapter tla = new TestListenerAdapter();
            testng.addListener(tla);
            testng.run();

            int failedCount = tla.getFailedTests().size();

            if (failedCount > 0) {
                System.out.println("❌ TestNG run FAILED at: "
                        + nowIST() + " | Failed Tests: " + failedCount);
            } else {
                System.out.println("✅ TestNG run SUCCESS at: " + nowIST());
            }

        } catch (Exception e) {
            System.out.println("❌ Error running TestNG at: " + nowIST());
            e.printStackTrace();
        }
    }

    // Find next run time
    private static ZonedDateTime getNextRunTime(ZonedDateTime now) {
        for (LocalTime time : RUN_TIMES) {
            ZonedDateTime candidate =
                    ZonedDateTime.of(LocalDate.now(IST_ZONE), time, IST_ZONE);

            if (candidate.isAfter(now)) {
                return candidate;
            }
        }

        // If all times passed today, schedule tomorrow at first slot
        return ZonedDateTime.of(
                LocalDate.now(IST_ZONE).plusDays(1),
                RUN_TIMES[0],
                IST_ZONE
        );
        
    }

    // Get current IST time
    private static String nowIST() {
        return ZonedDateTime.now(IST_ZONE).format(FORMATTER);
    }
}


