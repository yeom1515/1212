
package com.semp.doublexp;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerExpChangeEvent;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * 플레이어가 획득하는 경험치를 2배로 늘리는 플러그인
 */
public final class DoubleXPPlugin extends JavaPlugin implements Listener {

    private static final int XP_MULTIPLIER = 2;

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);

        getLogger().info(
                "DoubleXP enabled. Player XP multiplier: x"
                        + XP_MULTIPLIER
        );
    }

    @EventHandler
    public void onPlayerExpChange(PlayerExpChangeEvent event) {

        int originalAmount = event.getAmount();

        // 경험치가 0 이하라면 변경하지 않음
        if (originalAmount <= 0) {
            return;
        }

        // 경험치 2배 적용
        long multipliedAmount = (long) originalAmount * XP_MULTIPLIER;

        // 정수 범위를 초과하지 않도록 처리
        event.setAmount(
                (int) Math.min(Integer.MAX_VALUE, multipliedAmount)
        );
    }
}
