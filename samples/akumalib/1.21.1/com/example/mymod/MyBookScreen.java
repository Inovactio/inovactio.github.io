package com.example.mymod;

import com.inovactio.akumalib.client.BookScreen;
import com.inovactio.akumalib.client.MmnmGui;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

// --8<-- [start:main]
public class MyBookScreen extends BookScreen {

    private final List<Component> entries;

    public MyBookScreen(@Nullable Screen parent, List<Component> entries) {
        // the back arrow goes to parent
        super(Component.translatable("mymod.book.title"), parent);
        this.entries = entries;
    }

    /** Twelve lines on a page. */
    @Override
    protected int pages() {
        return Math.max(1, (this.entries.size() + 11) / 12);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        return button == 0 && this.clickArrows(mouseX, mouseY)
                || super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(g, mouseX, mouseY, partialTick);
        this.drawBook(g);
        g.drawString(
                this.font, this.title, this.left() + LEFT_PAGE, this.top() + PAGE_TOP,
                MmnmGui.INK, false);
        for (int i = 0; i < 12 && this.page * 12 + i < this.entries.size(); i++) {
            this.small(g, this.entries.get(this.page * 12 + i),
                    this.left() + RIGHT_PAGE, this.top() + PAGE_TOP + i * 10,
                    MmnmGui.INK);
        }
        this.drawBackArrow(g, mouseX, mouseY);
        this.drawPageArrows(g, mouseX, mouseY);
        super.render(g, mouseX, mouseY, partialTick);    // the buttons, if there are any
    }
}
// --8<-- [end:main]
