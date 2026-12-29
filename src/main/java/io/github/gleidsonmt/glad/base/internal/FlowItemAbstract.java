package io.github.gleidsonmt.glad.base.internal;

import io.github.gleidsonmt.glad.base.Anchor;
import io.github.gleidsonmt.glad.base.FlowItem;
import io.github.gleidsonmt.glad.base.Root;
import io.github.gleidsonmt.glad.base.dialog.WrapperEffect;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;

import java.util.logging.Logger;


/**
 * @author Gleidson Neves da Silveira | <a href="mailto:gleidisonmt@gmail.com">gleidisonmt@gmail.com</a> <br>
 * Create on  13/08/2025
 */
@SuppressWarnings("unchecked")
public abstract class FlowItemAbstract<T> implements FlowItem<T> {

    protected Region content;
    protected Pos pos;
    protected Insets insets = Insets.EMPTY;
    protected Anchor anchor = Anchor.NONE;
    protected boolean showing = false;

    protected boolean block = false;
    protected WrapperEffect with = null;

    protected Root root;

    public FlowItemAbstract(Root root) {
        this.root = root;
    }

    @Override
    public T anchor(Anchor anchor) {
        this.anchor = anchor;
        return (T) this;
    }

    @Override
    public T insets(Insets insets) {
        this.insets = insets;
        return (T) this;
    }

    @Override
    public T pos(Pos pos) {
        this.pos = pos;
        return (T) this;
    }

    @Override
    public T with(WrapperEffect wrapperEffect) {
        this.with = wrapperEffect;
        return (T) this;
    }

    @Override
    public T with(String wrapperEffect) {
        this.with = WrapperEffect.valueOf(wrapperEffect.toUpperCase());
        return (T) this;
    }

    @Override
    public boolean isShowing() {
        return showing;
    }

    @Override
    public void show() {
        showing = true;
    }

    @Override
    public void hide() {
        showing = false;

        if (this.content == null) { return; }

        root.getChildren().remove(this.content);

        // scenicView adds some nodes in the stage...
        // this line does ignore it to count the size of the items in root
        var items = root.getChildren().stream().filter(el -> {
            if (el.getId() == null) return true;
            else return !el.getId().startsWith("FXConnector");
        }).count();


        if (items == 2) { // there's no need to a foreground
            root.getForeground().order(7);
        } else {
            root.getForeground().order(7 - items);
        }
        
        reset();
    }

    public void reset() {
        pos = null;
        insets = Insets.EMPTY;
        anchor = Anchor.NONE;
        showing = false;
//        block = false;
        with = null;
    }
}
