package calculate;

import org.junit.Test;
import static org.junit.Assert.*;

public class EngineTest {

    @Test
    public void testPushCommand() {
        Context context = new Context();

        PushCommand cmd = new PushCommand();
        cmd.setArgs(new String[]{"PUSH", "5.5"});
        cmd.execute(context);

        assertEquals(5.5, context.peek(), 0.0001);
    }

    @Test
    public void testDefine() {
        Context context = new Context();

        DefineCommand cmd = new DefineCommand();
        cmd.setArgs(new String[]{"DEFINE", "x", "10"});
        cmd.execute(context);

        assertEquals(10.0, context.getValue("x"), 0.0001);
    }

    @Test
    public void testPushVariable() {
        Context context = new Context();

        DefineCommand def = new DefineCommand();
        def.setArgs(new String[]{"DEFINE", "a", "7"});
        def.execute(context);

        PushCommand push = new PushCommand();
        push.setArgs(new String[]{"PUSH", "a"});
        push.execute(context);

        assertEquals(7.0, context.peek(), 0.0001);
    }
}