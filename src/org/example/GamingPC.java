package org.example;

public class GamingPC {
    private final String cpu;
    private final String gpu;
    private final int ram;
    private final int ssd;
    private final boolean waterCooling;
    private final boolean rgb;

    private GamingPC(Builder builder) {
        this.cpu = builder.cpu;
        this.gpu = builder.gpu;
        this.ram = builder.ram;
        this.ssd = builder.ssd;
        this.waterCooling = builder.waterCooling;
        this.rgb = builder.rgb;
    }

    @Override
    public String toString() {
        return "GamingPC{" +
                "CPU='" + cpu + '\'' +
                ", GPU='" + gpu + '\'' +
                ", RAM=" + ram + " GB" +
                ", SSD=" + ssd + " GB" +
                ", Water Cooling=" + (waterCooling ? "Yes" : "No") +
                ", RGB Lighting=" + (rgb ? "Yes" : "No") +
                '}';
    }

    public static class Builder {
        private final String cpu;
        private final String gpu;

        private int ram = 8;
        private int ssd = 256;
        private boolean waterCooling = false;
        private boolean rgb = false;

        public Builder(String cpu, String gpu) {
            this.cpu = cpu;
            this.gpu = gpu;
        }

        public Builder ram(int ram) {
            this.ram = ram;
            return this;
        }

        public Builder ssd(int ssd) {
            this.ssd = ssd;
            return this;
        }

        public Builder waterCooling(boolean waterCooling) {
            this.waterCooling = waterCooling;
            return this;
        }

        public Builder rgb(boolean rgb) {
            this.rgb = rgb;
            return this;
        }

        public GamingPC build() {
            return new GamingPC(this);
        }
    }
}
