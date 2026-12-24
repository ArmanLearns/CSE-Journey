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
