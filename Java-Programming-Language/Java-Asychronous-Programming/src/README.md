# Java Asynchronous Programming Examples

Requires JDK 21 or newer. Run any file directly, no separate compile step:

    java SyncVsAsync.java

| File | Topic |
|---|---|
| SyncVsAsync | Sync vs async timing |
| RawThread | Raw `Thread` |
| ExecutorAndFuture | `ExecutorService` and `Future` |
| StartingAsync | `supplyAsync` / `runAsync` |
| ThenApplyAcceptRun | `thenApply` / `thenAccept` / `thenRun` |
| ThenCompose | `thenCompose` |
| ThenCombine | `thenCombine` |
| AllOfAnyOf | `allOf` / `anyOf` |
| ErrorHandling | `exceptionally` / `handle` / `whenComplete` |
| Timeouts | `orTimeout` / `completeOnTimeout` |
| CustomExecutor | Custom executor |
| ApplyVsApplyAsync | `thenApply` vs `thenApplyAsync` |
| Realistic | Parallel fetch and combine |
| VirtualThreads | Virtual threads (Java 21+) |
| SharedState | Race conditions and `AtomicInteger` |
| CommonPoolStarvation | Blocking the common pool |
