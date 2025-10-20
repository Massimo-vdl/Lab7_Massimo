package lab7_massimo;

import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.PathTransition;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 *
 * @author 2369824
 */
public class Lab7_Massimo extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {

        Pane leftPane = new Pane();
        leftPane.setPrefSize(320, 300);

        Circle circle = new Circle(25, Color.YELLOW);
        circle.setCenterX(100);
        circle.setCenterY(100);

        double x = 60, y = 60, w = 200, h = 150;
        Path path = new Path(
                new MoveTo(x, y),
                new LineTo(x + w, y),
                new LineTo(x + w, y + h),
                new LineTo(x, y + h),
                new LineTo(x, y)
        );
        path.setStroke(Color.GRAY);
        path.setStrokeWidth(1);

        leftPane.getChildren().addAll(path, circle);

        Pane rightPane = new Pane();
        rightPane.setPrefSize(320, 300);

        Rectangle ObjB = new Rectangle(50, 30, Color.BLUE);
        ObjB.setX(130);
        ObjB.setY(150);
        rightPane.getChildren().add(ObjB);

        Button start = new Button("Start");
        start.setMinHeight(20);
        start.setMinWidth(50);
        start.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        Button reset = new Button("Reset");
        reset.setMinHeight(20);
        reset.setMinWidth(50);
        reset.setStyle("-fx-background-color: #FFCCCC;-fx-text-fill: black;"
        );
        Button exit = new Button("Exit");
        exit.setMinHeight(20);
        exit.setMinWidth(50);

        HBox buttons = new HBox(30, start, reset, exit);
        buttons.setAlignment(Pos.CENTER);

        HBox animations = new HBox(10, leftPane, rightPane);
        animations.setAlignment(Pos.CENTER);

        VBox root = new VBox(animations, buttons);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 700, 420);
        stage.setScene(scene);
        stage.show();

        PathTransition pT = new PathTransition();
        pT.setDuration(Duration.seconds(8));
        pT.setPath(path);
        pT.setNode(circle);
        pT.setOrientation(PathTransition.OrientationType.ORTHOGONAL_TO_TANGENT);
        pT.setCycleCount(Animation.INDEFINITE);
        pT.setAutoReverse(true);

        FadeTransition fade = new FadeTransition(Duration.seconds(2), ObjB);
        fade.setFromValue(1.0);
        fade.setToValue(0.3);

        ScaleTransition scale = new ScaleTransition(Duration.seconds(2), ObjB);
        scale.setToX(1.5);
        scale.setToY(1.5);

        RotateTransition rotate = new RotateTransition(Duration.seconds(2), ObjB);
        rotate.setByAngle(360);

        TranslateTransition translate = new TranslateTransition(Duration.seconds(2), ObjB);
        translate.setByY(-80);

        SequentialTransition sT = new SequentialTransition(fade, scale, rotate, translate);
        sT.setCycleCount(Animation.INDEFINITE);
        sT.setAutoReverse(true);

        start.setOnAction(e -> {
            pT.play();
            sT.play();
        });

        reset.setOnAction(e -> {
            pT.stop();
            sT.stop();
            circle.setTranslateX(0);
            circle.setTranslateY(0);
            circle.setRotate(0);
            ObjB.setOpacity(1.0);
            ObjB.setScaleX(1.0);
            ObjB.setScaleY(1.0);
            ObjB.setRotate(0);
            ObjB.setTranslateY(0);
        });

        exit.setOnAction(e -> stage.close());
    }

}
