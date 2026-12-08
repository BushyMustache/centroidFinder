package io.github.BushyMustache.centroidFinder;

import java.nio.file.Path;
import java.util.List;

/**
 * The main application for analyzing a video.
 * After inputting a correct argument, the app will read the video,
 * calculate the centroid coordinates and write them to a CSV file named
 * output.csv that will either be updated or created in the sampleOutput folder.
 * 
 * Make sure to add these four things in order in the arguments.
 * <videoPath> <outputDirectory> <targetColor> <threshold>
 * 
 * Example: "src/sampleInput/video.mp4 sampleOutput #FFFFFF 10"
 */
public class VideoMain {
    public static void main(String[] args) {

        try {
            // Read the arguments passed by Express.
            if (args.length != 4 && args.length != 7) {
                throw new IllegalArgumentException(
                    "Expected: <videoPath> <outputDirectory> <targetColor> <threshold>" +
                    "<targetColor> <threshold> " +
                    "[<sourceColor> <replacementColor> <replacementThreshold>]"
                );
            }

            String videoPath = args[0];
            Path outputDirectory = Path.of(args[1]);
            int targetColor = Integer.parseInt(args[2], 16);
            int threshold = Integer.parseInt(args[3]);
            boolean replacementEnabled = args.length == 7;

            int sourceColor = 0;
            int replacementColor = 0;
            int replacementThreshold = 0;

            if (replacementEnabled) {
                sourceColor = Integer.parseInt(args[4], 16);
                replacementColor = Integer.parseInt(args[5], 16);
                replacementThreshold = Integer.parseInt(args[6]);

                if (replacementThreshold < 0 || replacementThreshold > 442) {
                    throw new IllegalArgumentException(
                        "Replacement threshold must be between 0 and 442."
                    );
                }
            }

            System.out.println("Color replacement enabled: " + replacementEnabled);

            if (replacementEnabled) {
                System.out.printf("Source color: #%06X%n", sourceColor);
                System.out.printf("Replacement color: #%06X%n", replacementColor);
                System.out.println("Replacement threshold: " + replacementThreshold);
            }

            ColorDistanceFinder distanceFinder =
                new EuclideanColorDistance();

                ImageColorReplacer colorReplacer = null;
                if (replacementEnabled) {
                    colorReplacer = new DistanceImageColorReplacer(
                        distanceFinder,
                        sourceColor,
                        replacementColor,
                        replacementThreshold
                    );
                }

            ImageBinarizer binarizer =
                new DistanceImageBinarizer(
                    distanceFinder,
                    targetColor,
                    threshold
                );

            ImageGroupFinder groupFinder =
                new BinarizingImageGroupFinder(
                    binarizer,
                    new DfsBinaryGroupFinder(),
                    colorReplacer
                );

            VideoProcessor processor = new VideoProcessor(groupFinder);

            List<FrameAnalysis> results =
                processor.processVideo(videoPath);

            CsvWriter csvWriter = new CsvWriter();

            csvWriter.write(
                outputDirectory.resolve("output.csv"),
                results
            );

            System.out.println("Video processing completed.");
        } catch (Exception e) {
            System.err.println("Error processing video:");
            e.printStackTrace();
            System.exit(1);
        }
    }
}