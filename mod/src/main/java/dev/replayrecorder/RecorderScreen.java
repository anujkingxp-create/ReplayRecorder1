package dev.replayrecorder;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class RecorderScreen extends Screen {
    private int tab = 0;

    public RecorderScreen() { super(Text.literal("Replay Recorder")); }

    @Override
    protected void init() {
        int left = this.width / 2 - 105;
        int top = this.height / 2 - 70;
        addDrawableChild(ButtonWidget.builder(Text.literal("Start Rec"), b ->
            ReplayRecorderClient.notifyPlayer("Connect the Android companion to start recording.")
        ).dimensions(left, top + 35, 100, 22).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Stop Rec"), b ->
            ReplayRecorderClient.notifyPlayer("Stop control is not connected yet.")
        ).dimensions(left + 110, top + 35, 100, 22).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Replays"), b -> tab = 1)
            .dimensions(left, top + 65, 100, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Settings"), b -> tab = 2)
            .dimensions(left + 110, top + 65, 100, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Close"), b -> close())
            .dimensions(left + 55, top + 100, 100, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        int left = width / 2 - 120, top = height / 2 - 90;
        context.fill(left, top, left + 240, top + 150, 0xEE21152F);
        context.fill(left, top, left + 240, top + 4, 0xFFFF4FCB);
        context.drawCenteredTextWithShadow(textRenderer, "REPLAY RECORDER", width / 2, top + 12, 0xFFFF8BDD);
        String info = tab == 1 ? "Replay library (companion integration pending)"
                    : tab == 2 ? "Capture settings are managed by Android"
                    : "Android screen capture companion required";
        context.drawCenteredTextWithShadow(textRenderer, info, width / 2, top + 24, 0xFFFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override public boolean shouldPause() { return false; }
}
