package de.niclasl.herobrines_world.client.screen;

import de.niclasl.herobrines_world.common.network.message.SyncChipPacket;
import de.niclasl.herobrines_world.common.registries.menus.SmartChipMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class SmartChipScreen extends AbstractContainerScreen<SmartChipMenu> {

    private int range;
    private int speed;
    private int keepAmount;

    private EditBox rangeBox;
    private EditBox speedBox;
    private EditBox keepAmountBox;

    public SmartChipScreen(SmartChipMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    protected void init() {
        super.init();

        loadData();

        addRenderableWidget(Button.builder(Component.literal("-"), _ -> adjustBox(rangeBox, -1, 16))
                .bounds(this.leftPos + 10, row(0), 20, 20).build());
        rangeBox = new EditBox(this.font, this.leftPos + 35, row(0), 80, 20, Component.literal("Range"));
        rangeBox.setValue(String.valueOf(range));
        addNumberLimiter(rangeBox, 4, 16);
        addRenderableWidget(rangeBox);
        addRenderableWidget(Button.builder(Component.literal("+"), _ -> adjustBox(rangeBox, 1, 16))
                .bounds(this.leftPos + 120, row(0), 20, 20).build());

        addRenderableWidget(Button.builder(Component.literal("-"), _ -> adjustBox(speedBox, -1, 2))
                .bounds(this.leftPos + 10, row(1), 20, 20).build());
        speedBox = new EditBox(this.font, this.leftPos + 35, row(1), 80, 20, Component.literal("Speed"));
        speedBox.setValue(String.valueOf(speed));
        addNumberLimiter(speedBox, 0, 2);
        addRenderableWidget(speedBox);
        addRenderableWidget(Button.builder(Component.literal("+"), _ -> adjustBox(speedBox, 1, 2))
                .bounds(this.leftPos + 120, row(1), 20, 20).build());

        addRenderableWidget(Button.builder(Component.literal("-"), _ -> adjustBox(keepAmountBox, -1, 64))
                .bounds(this.leftPos + 10, row(2), 20, 20).build());
        keepAmountBox = new EditBox(this.font, this.leftPos + 35, row(2), 80, 20, Component.literal("KeepAmount"));
        keepAmountBox.setValue(String.valueOf(keepAmount));
        addNumberLimiter(keepAmountBox, 1, 64);
        addRenderableWidget(keepAmountBox);
        addRenderableWidget(Button.builder(Component.literal("+"), _ -> adjustBox(keepAmountBox, 1, 64))
                .bounds(this.leftPos + 120, row(2), 20, 20).build());

        buildSaveButton(row(5));
    }

    private void loadData() {
        var transfer = menu.getTransferData();

        speed = transfer.speed();
        range = transfer.range();
        keepAmount = transfer.keepAmount();
    }

    private void buildSaveButton(int row) {
        addRenderableWidget(Button.builder(Component.translatable("gui.herobrines_world.smart_chip.save"), _ -> saveAll())
                .bounds(this.leftPos + 10, row, 160, 20).build());
    }

    private void saveAll() {
        int range = parseBox(rangeBox);
        int speed = parseBox(speedBox);
        int keepAmount = parseBox(keepAmountBox);

        ClientPacketDistributor.sendToServer(
                new SyncChipPacket(
                        range,
                        speed,
                        keepAmount
                )
        );
    }

    public void addNumberLimiter(@NotNull EditBox box, int min, int max) {
        box.setResponder(input -> {
            if (input.isEmpty()) {
                return;
            }

            if (!onlyDigits(input)) {
                box.setValue(
                        input.chars()
                                .filter(Character::isDigit)
                                .collect(
                                        StringBuilder::new,
                                        StringBuilder::appendCodePoint,
                                        StringBuilder::append
                                )
                                .toString()
                );
                return;
            }

            try {
                int value = Integer.parseInt(input);

                if (value < min) {
                    box.setValue(String.valueOf(min));
                } else if (value > max) {
                    box.setValue(String.valueOf(max));
                }
            } catch (NumberFormatException ignored) {
                box.setValue(String.valueOf(min));
            }
        });
    }

    private boolean onlyDigits(@NotNull String s) {
        if (s.isEmpty()) return true;
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) return false;
        }
        return true;
    }

    private int parseBox(EditBox box) {
        if (box == null) {
            throw new IllegalStateException("Eine EditBox wurde nicht initialisiert.");
        }

        try {
            return Integer.parseInt(box.getValue());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private void adjustBox(@NotNull EditBox box, int delta, int max) {
        try {
            int value = Integer.parseInt(box.getValue());
            value += delta;
            if (value < 0) value = 0;
            if (value > max) value = max;
            box.setValue(String.valueOf(value));
        } catch (NumberFormatException e) {
            box.setValue("0");
        }
    }

    private int row(int index) {
        return this.topPos + 35 + (index * 25);
    }

    @Override
    public void extractBackground(@NonNull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
    }

    @Override
    protected void extractLabels(@NonNull GuiGraphicsExtractor graphics, int xm, int ym) {
    }
}