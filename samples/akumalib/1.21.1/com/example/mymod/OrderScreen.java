package com.example.mymod;

import com.inovactio.akumalib.client.NoteScreen;
import com.inovactio.akumalib.client.ParchmentNote;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import xyz.pixelatedw.mineminenomi.ui.widgets.PlankButton;

// --8<-- [start:main]
public class OrderScreen extends NoteScreen {

    private static final int WIDTH = 176;
    private static final int HEIGHT = 80;
    private final ItemStack wanted;
    private PlankButton deliver;

    public OrderScreen(ItemStack wanted) {
        super(Component.translatable("mymod.order.title"));
        this.wanted = wanted;
    }

    private int x() { return (this.width - WIDTH) / 2; }
    private int y() { return (this.height - HEIGHT) / 2; }

    @Override
    protected void init() {
        int right = this.x() + WIDTH - MARGIN;
        this.deliver =
                this.addRenderableWidget(new PlankButton(right - 56, this.y() + 50, 56, 20,
                Component.translatable("mymod.order.deliver"), button -> this.onClose()));
        this.refresh();
    }

    /** Each tick: what the player carries may have changed. */
    @Override
    protected void refresh() {
        this.deliver.active = this.minecraft.player.getInventory().contains(this.wanted);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(g, mouseX, mouseY, partialTick);
        this.sheet(g, this.x(), this.y(), WIDTH, HEIGHT);
        this.title(g, this.x(), this.y());
        this.slot(g, this.wanted, this.x() + MARGIN, this.y() + 26);
        boolean over =
                ParchmentNote.overSlot(mouseX, mouseY, this.x() + MARGIN, this.y() + 26);
        // the buttons, then the tooltip of the item under the mouse
        this.renderOver(
                g, mouseX, mouseY, partialTick, over ? this.wanted : ItemStack.EMPTY,
                null);
    }
}
// --8<-- [end:main]
