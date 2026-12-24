package io.github.gleidsonmt.glad;

/**
 * @author Gleidson Neves da Silveira | <a href="mailto:gleidisonmt@gmail.com">gleidisonmt@gmail.com</a> <br>
 * Created on 11/10/2026
 */
public class Launch {

    public static MODE mode = MODE.RUN;

    public enum MODE {
        DEV, RUN, DEBUG, BACKGROUND;
    }
}