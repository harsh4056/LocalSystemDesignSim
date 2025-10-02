package simulation.core;

public  class Task {
    private int taskId;
    private String key;
    private String operation; // add, mul, pow
    private int a;
    private int b;
    private boolean writeBack;

    public Task(int taskId, String key, String operation, int a, int b, boolean writeBack) {
        this.taskId = taskId;
        this.key = key;
        this.operation = operation;
        this.a = a;
        this.b = b;
        this.writeBack = writeBack;
    }

    // Getters
    public int getTaskId() { return taskId; }
    public String getKey() { return key; }
    public String getOperation() { return operation; }
    public int getA() { return a; }
    public int getB() { return b; }
    public boolean isWriteBack() { return writeBack; }

    // Abstract method (must be implemented by subclasses)
    public int compute() {
        switch (operation) {
            case "add":
                return a + b;
            case "mul":
                return a * b;
            case "pow":
                return (int) Math.pow(a, b);
            default:
                throw new UnsupportedOperationException("Unknown operation: " + operation);
        }
    }
}
