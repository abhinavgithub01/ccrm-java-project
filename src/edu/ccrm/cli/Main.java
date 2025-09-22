// FILE: src/edu/ccrm/cli/Main.java
package edu.ccrm.cli;

/**
 * The main entry point for the CCRM application.
 */
public class Main {
    public static void main(String[] args) {
        // To run with assertions, use the VM option: -ea
        // Example: java -ea edu.ccrm.cli.Main
        CliManager cliManager = new CliManager();
        cliManager.start();
    }
}
// END OF FILE: src/edu/ccrm/cli/Main.java