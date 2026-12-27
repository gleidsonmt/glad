package io.github.gleidsonmt.glad.base.internal;

import io.github.gleidsonmt.glad.base.Anchor;
import io.github.gleidsonmt.glad.base.Drawer;
import io.github.gleidsonmt.glad.base.Root;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

/**
 * Description:
 *
 * @author Gleidson Neves da Silveira | <a href="mailto:gleidisonmt@gmail.com">gleidisonmt@gmail.com</a> <br>
 * Create on 02/06/2026
 */
public class DrawerImpl extends DialogAbstract<Drawer> implements Drawer {

    private Node content;

    public DrawerImpl(Root root) {
        super(root);
    }

    @Override
    public boolean isShowing() {
        return super.isShowing();
    }

    //
    @Override
    public void show() {
        show(Pos.CENTER_LEFT);
    }

    public void show(Pos pos) {
        show(Pos.CENTER_LEFT, Anchor.LEFT);
    }

    private Timeline timeline = new Timeline();

    public void show(Pos pos, Anchor anchor) {
        if (showing) return;

        var width = 0;
        var height = 0;

        switch (pos.getHpos()) {
            case CENTER, LEFT, RIGHT -> width = 300;
        }

        switch (pos.getVpos()) {
            case TOP, BOTTOM, CENTER -> height = 300;
        }

        this.content.setViewOrder(4);
        root.getForeground().restyle(with, 5);

        root.flow()
                .content((Region) this.content)
                .with(this.with)
                .width(width)
                .height(height)
                .pos(pos)
                .anchor(anchor)
                .show();


        super.show();

        this.content.setViewOrder(1);


        if (timeline.getStatus() == Animation.Status.RUNNING) {
            return;
        }


        switch (pos.getHpos()) {
            case LEFT -> {
                timeline.getKeyFrames().setAll(
                        new KeyFrame(Duration.millis(0),
                                new KeyValue(content.translateXProperty(), -300)),
                        new KeyFrame(Duration.millis(100),
                                new KeyValue(content.translateXProperty(), 0))
                );
            }
            case RIGHT -> {
                timeline.getKeyFrames().setAll(
                        new KeyFrame(Duration.millis(0),
                                new KeyValue(content.translateXProperty(), 300)),
                        new KeyFrame(Duration.millis(100),
                                new KeyValue(content.translateXProperty(), 0))
                );
            }

        }

        timeline.setRate(1);
        timeline.play();

        timeline.setOnFinished(e -> {
            this.content.setTranslateX(0);
            this.content.setTranslateY(0);
        });

    }

    @Override
    public Drawer content(Node content) {
        this.content = content;
        return this;
    }

    @Override
    public void hide() {

//        if (!isShowing()) return;
        if (this.content == null) return;
//        root.getChildren().remove(this.content);
        this.content.setTranslateX(0);
//        StackPane.clearConstraints(this.content);
//        this.width.set(-1);
//        this.height.set(-1);
        root.flow().remove(this.content);
        super.hide();
    }
}
