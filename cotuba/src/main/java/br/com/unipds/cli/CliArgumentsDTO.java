package br.com.unipds.cli;

public class CliArgumentsDTO {

    private final String dir;
    private final String format;
    private final String output;
    private final boolean verbose;

    public CliArgumentsDTO(String dir, String format, String output, boolean verbose) {
        this.dir = dir;
        this.format = format;
        this.output = output;
        this.verbose = verbose;
    }

    public String getDir() {
        return dir;
    }

    public String getFormat() {
        return format;
    }

    public String getOutput() {
        return output;
    }

    public boolean isVerbose() {
        return verbose;
    }

}
