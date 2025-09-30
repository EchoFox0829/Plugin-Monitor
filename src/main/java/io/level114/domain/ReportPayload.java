package io.level114.domain;

import java.util.List;

public final class ReportPayload {
    private List<Player> activePlayers;
    private List<String> plugins;
    private int tpsMillis;
    private int maxPlayers;
    private SystemInfo systemInfo;
    private long uptimeMs;
    private MemoryRamInfo memoryRamInfo;

    public List<Player> getActivePlayers() { return activePlayers; }
    public void setActivePlayers(List<Player> activePlayers) { this.activePlayers = activePlayers; }

    public List<String> getPlugins() { return plugins; }
    public void setPlugins(List<String> plugins) { this.plugins = plugins; }

    public int getTpsMillis() { return tpsMillis; }
    public void setTpsMillis(int tpsMillis) { this.tpsMillis = tpsMillis; }

    public int getMaxPlayers() { return maxPlayers; }
    public void setMaxPlayers(int maxPlayers) { this.maxPlayers = maxPlayers; }

    public SystemInfo getSystemInfo() { return systemInfo; }
    public void setSystemInfo(SystemInfo systemInfo) { this.systemInfo = systemInfo; }

    public long getUptimeMs() { return uptimeMs; }
    public void setUptimeMs(long uptimeMs) { this.uptimeMs = uptimeMs; }

    public MemoryRamInfo getMemoryRamInfo() { return memoryRamInfo; }
    public void setMemoryRamInfo(MemoryRamInfo memoryRamInfo) { this.memoryRamInfo = memoryRamInfo; }
}


