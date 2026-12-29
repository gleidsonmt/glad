package io.github.gleidsonmt.glad.controls.avatar;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

/**
 * @author Gleidson Neves da Silveira | <a href="mailto:gleidisonmt@gmail.com">gleidisonmt@gmail.com</a> <br>
 * Create on  05/04/2024
 */
@SuppressWarnings("unused")
public class AvatarView extends Rectangle {

    private final ObjectProperty<Image> image = new SimpleObjectProperty<>();

    public AvatarView() {
        this(null);
    }

    public AvatarView(Image image) {
        this(image, 40);
    }

    public AvatarView(Image image, double radius) {
        this(image, radius, radius);
    }

    public AvatarView(Image image, double radius, double size) {
        this(image, radius, size, size);
    }

    public AvatarView(Image image, double arc, double width, double height) {
        this(image, arc, 0,0, width, height);
    }

    public AvatarView(Image image, double arc, double x, double y, double width, double height) {
        this(image, arc, x,y,width, height, true);
    }

    public AvatarView(Image image, double arc, double x, double y, double width, double height, boolean proportional) {
        getStyleClass().add("avatar-view");
        if (image != null)
            this.setFill(new ImagePattern(image, 0,0, 1f, 1f, proportional));

        setWidth(width);
        setHeight(height);

        setArcWidth(arc);
        setArcHeight(arc);

        this.image.addListener((_, _, newValue) -> {
            if (newValue != null) {
                this.setFill(new ImagePattern(newValue, x, y, 1f, 1f, proportional));
            }
        });

    }

    public void setSize(double s) {
        setWidth(s);
        setHeight(s);
    }

    public void setRadius(double s) {
        setArcWidth(s);
        setArcHeight(s);
    }

    public double getRadius() {
        return getArcWidth();
    }

    public Image getImage() {
        return image.get();
    }

    public ObjectProperty<Image> imageProperty() {
        return image;
    }

    public void setImage(Image image) {
        this.image.set(image);
    }


}
