import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class DisplayImages extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Load images (replace with your actual file paths or URLs)
        ImageView img1 = new ImageView(new Image("file:img1.png"));
        ImageView img2 = new ImageView(new Image("file:img2.png"));
        ImageView img3 = new ImageView(new Image("file:img3.png"));
        ImageView img4 = new ImageView(new Image("file:img4.png"));

        // Optional: set consistent size for images
        img1.setFitWidth(150); img1.setFitHeight(150);
        img2.setFitWidth(150); img2.setFitHeight(150);
        img3.setFitWidth(150); img3.setFitHeight(150);
        img4.setFitWidth(150); img4.setFitHeight(150);

        // Create GridPane and add images in 2x2 layout
        GridPane pane = new GridPane();
        pane.add(img1, 0, 0);
        pane.add(img2, 1, 0);
        pane.add(img3, 0, 1);
        pane.add(img4, 1, 1);

        // Create scene and show stage
        Scene scene = new Scene(pane, 400, 400);
        primaryStage.setTitle("Display Images in GridPane");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

