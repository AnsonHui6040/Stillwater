package hk.anson.grind;

// Local predictions set the DataSlot directly. Only incoming menu data calls setData.
/** Read-only bridge from the menu mixin to the anvil executor. */
public interface BatchCostSync {
    long stillwater$revision();
    int stillwater$serverCost();
}
