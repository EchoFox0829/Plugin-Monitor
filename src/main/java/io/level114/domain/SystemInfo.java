package io.level114.domain;

public final class SystemInfo {
    private String cpuModel;
    private int cpuCores;
    private int cpuThreads;
    private MemoryRamInfo memoryRamInfo;
    private String javaVersion;
    private String osName;
    private String osVersion;
    private String osArch;
    private long uptimeMs;

    public String getCpuModel() { return cpuModel; }
    public void setCpuModel(String cpuModel) { this.cpuModel = cpuModel; }

    public int getCpuCores() { return cpuCores; }
    public void setCpuCores(int cpuCores) { this.cpuCores = cpuCores; }

    public int getCpuThreads() { return cpuThreads; }
    public void setCpuThreads(int cpuThreads) { this.cpuThreads = cpuThreads; }

    public MemoryRamInfo getMemoryRamInfo() { return memoryRamInfo; }
    public void setMemoryRamInfo(MemoryRamInfo memoryRamInfo) { this.memoryRamInfo = memoryRamInfo; }

    public String getJavaVersion() { return javaVersion; }
    public void setJavaVersion(String javaVersion) { this.javaVersion = javaVersion; }

    public String getOsName() { return osName; }
    public void setOsName(String osName) { this.osName = osName; }

    public String getOsVersion() { return osVersion; }
    public void setOsVersion(String osVersion) { this.osVersion = osVersion; }

    public String getOsArch() { return osArch; }
    public void setOsArch(String osArch) { this.osArch = osArch; }

    public long getUptimeMs() { return uptimeMs; }
    public void setUptimeMs(long uptimeMs) { this.uptimeMs = uptimeMs; }
}


