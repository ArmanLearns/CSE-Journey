# Process states

A **ready** process could run if the scheduler gave it the CPU. A **waiting** process needs an event, such as a completed disk read, before it can run.

```mermaid
stateDiagram-v2
    New --> Ready: Admitted
    Ready --> Running: Dispatched
    Running --> Ready: Time slice expires
    Running --> Waiting: Blocking I/O
    Waiting --> Ready: I/O completes
    Running --> Terminated: Exits
```

## Trace a file read

1. A process enters the ready queue and the scheduler dispatches it.
2. It requests a blocking file read. While the read is pending, another process can run.
3. The read completes. The original process becomes **ready**, even if the CPU is busy.
4. The scheduler dispatches it again. It finishes processing the data and exits.

**Quick check** — A process loses the CPU when its time slice expires. Is it waiting?

It is ready. It can continue as soon as it gets CPU time. In this five-state model, a ready process must run before it can issue a blocking request.

## What survives a context switch?

Suppose P1 is running and P2 is ready on a single CPU. Each process has a **process control block (PCB)** that records its ID, state and information the OS needs to resume it.

1. P1's time slice expires. The OS saves its CPU context, including the program counter and register values, and marks P1 ready.
2. The scheduler selects P2. The OS restores P2's saved context and P2 runs.
3. When P1 gets the CPU again, its saved program counter tells the CPU where to resume. Its registers still hold the intermediate values it was using.

For example, if P1 had a running sum in a register, restoring only the program counter would put execution at the right instruction but could leave P2's value in that register.
