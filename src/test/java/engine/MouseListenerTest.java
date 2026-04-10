package engine;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.lwjgl.glfw.GLFW.GLFW_PRESS;
import static org.lwjgl.glfw.GLFW.GLFW_RELEASE;

public class MouseListenerTest {

    @Test
    void testMousePosition() {
        MouseListener.mousePosCallback(0,100,200);

        assertEquals(100,MouseListener.getX());
        assertEquals(200,MouseListener.getY());
    }

    @Test
    void testMouseButtonPress() {
        MouseListener.mouseButtonCallback(0,0,GLFW_PRESS,0);
        assertTrue(MouseListener.mouseButtonDown(0));
    }

    @Test
    void testMouseButtonRelease() {
        MouseListener.mouseButtonCallback(0,0,GLFW_PRESS,0);
        MouseListener.mouseButtonCallback(0,0,GLFW_RELEASE,0);

        assertFalse(MouseListener.mouseButtonDown(0));
    }

    @Test
    void testDragging() {
        MouseListener.mouseButtonCallback(0,0,GLFW_PRESS,0);
        MouseListener.mousePosCallback(0,50,60);

        assertTrue(MouseListener.isDragging());
    }

    @Test
    void testDeltaMovement() {
        MouseListener.mousePosCallback(0,10,20);
        MouseListener.mousePosCallback(0,30,50);

        assertEquals(20,MouseListener.getDx());
        assertEquals(30,MouseListener.getDy());
    }

    @Test
    void testMouseScrollCallback() {
        MouseListener.mouseScrollCallback(0,2.5,-1.0);

        assertEquals(2.5f,MouseListener.getScrollX());
        assertEquals(-1.0f,MouseListener.getScrollY());
    }

}
