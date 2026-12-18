package hk.anson.grind;

/** Client ticks only. Waiting for the server is separate from waiting for fish. */
final class BatchFishingPlan {
    enum Action { WAIT, CAST, REEL, STOP }
    private int cooldown, dry, age, failures;
    private boolean reeling;
    private int retry;

    void awaitCast() { cooldown=60; }
    void afterMeal() { cooldown=8; }
    void reset() { cooldown=dry=age=failures=retry=0; reeling=false; }

    Action advance(boolean hook, boolean water, boolean bite, boolean snag) {
        if (!hook) {
            age=dry=0;
            if (reeling) {
                reeling=false;
                cooldown=20;
            }
            if (cooldown>0) { cooldown--; return Action.WAIT; }
            if (failures>=3) return Action.STOP;
            awaitCast(); // a missing spawn / lost rod use is retried every three seconds
            return Action.CAST;
        }
        if (snag) return Action.STOP;
        if (reeling) {
            if (--cooldown>0) return Action.WAIT;
            if (++retry>=3) return Action.STOP;
            cooldown=60;
            return Action.REEL;
        }
        age++;
        if (water || bite) { dry=0; failures=0; }
        else dry++;
        if (!bite && dry<60 && age<1800) return Action.WAIT;
        if (dry>=60) failures++;
        reeling=true;
        cooldown=60;
        retry=0;
        return Action.REEL;
    }
}
