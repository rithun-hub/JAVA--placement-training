import java.util.Arrays;

public class WorkerIds {

    public static void initWorkerIds(String[] workerIds, String prefix) {

        if (workerIds.length >= 10000) {

            Arrays.parallelSetAll(workerIds,
                i -> String.format("%s%03d", prefix, i));

        } else {

            Arrays.setAll(workerIds,
                i -> String.format("%s%03d", prefix, i));
        }
    }

    public static void main(String[] args) {

        String[] workerIds = new String[5];

        initWorkerIds(workerIds, "worker-");

        System.out.println(Arrays.toString(workerIds));
    }
}