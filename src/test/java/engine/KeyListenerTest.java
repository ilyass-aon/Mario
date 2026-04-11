package engine;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.lwjgl.glfw.GLFW.*;

public class KeyListenerTest {

    @Test
    void testKeyPressed() {
        KeyListener.keyCallback(0,65,0,GLFW_PRESS,0);
        assertTrue(KeyListener.isKeyPressed(65));
    }

    @Test
    void testKeyReleased() {
        KeyListener.keyCallback(0,65,0,GLFW_PRESS,0);
        KeyListener.keyCallback(0,65,0,GLFW_RELEASE,0);

        assertFalse(KeyListener.isKeyPressed(65));

    }

    @Test
    void testMultipleKeyPressed() {
        KeyListener.keyCallback(0,68,0,GLFW_PRESS,0);
        KeyListener.keyCallback(0,65,0,GLFW_PRESS,0);

        assertTrue(KeyListener.isKeyPressed(68));
        assertTrue(KeyListener.isKeyPressed(65));
    }

    @Test
    void testSpaceKeyPress() {
        KeyListener.keyCallback(0, GLFW_KEY_SPACE, 0, GLFW_PRESS, 0);

        assertTrue(KeyListener.isKeyPressed(GLFW_KEY_SPACE));
    }

}
