package in.xiandan.countdowntimer;

// Source file: SourceFile
// Generic Signature: Ljava/lang/Enum<Lin/xiandan/countdowntimer/TimerState;>;
public final enum TimerState {
    private static final in.xiandan.countdowntimer.TimerState[] $VALUES;
    public static final in.xiandan.countdowntimer.TimerState FINISH;
    public static final in.xiandan.countdowntimer.TimerState PAUSE;
    public static final in.xiandan.countdowntimer.TimerState START;

    static {
        TimerState v0 = new TimerState("START", 0);
        TimerState.START = v0;
        TimerState v1 = new TimerState("PAUSE", 1);
        TimerState.PAUSE = v1;
        TimerState v3 = new TimerState("FINISH", 2);
        TimerState.FINISH = v3;
        new TimerState[][3][0] = v0;
        new TimerState[][3][1] = v1;
        new TimerState[][3][2] = v3;
        TimerState.$VALUES = new TimerState[][3];
    }

    // Signature: ()V
    private TimerState(String p0, int p1) {
        super(p0, p1);
    }

    public static in.xiandan.countdowntimer.TimerState valueOf(String p0) {
        Enum p0 = Enum.valueOf(TimerState.class, p0);
        return ((TimerState) p0);
    }

    public static in.xiandan.countdowntimer.TimerState[] values() {
        Object v0 = TimerState.$VALUES.clone();
        return ((TimerState[]) v0);
    }

}