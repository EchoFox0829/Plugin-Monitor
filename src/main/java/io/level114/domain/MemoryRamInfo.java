package io.level114.domain;

public final class MemoryRamInfo {
    private long totalMemoryBytes;
    private long usedMemoryBytes;
    private long freeMemoryBytes;

    public long getTotalMemoryBytes() { return totalMemoryBytes; }
    public void setTotalMemoryBytes(long totalMemoryBytes) { this.totalMemoryBytes = totalMemoryBytes; }

    public long getUsedMemoryBytes() { return usedMemoryBytes; }
    public void setUsedMemoryBytes(long usedMemoryBytes) { this.usedMemoryBytes = usedMemoryBytes; }

    public long getFreeMemoryBytes() { return freeMemoryBytes; }
    public void setFreeMemoryBytes(long freeMemoryBytes) { this.freeMemoryBytes = freeMemoryBytes; }
}


