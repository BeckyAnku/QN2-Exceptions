# QN2 Exceptions - Project 2

## Written answer

The `mystery()` method prints `A`, then `C`, and the caller prints `3`. The reason is that the `finally` block executes even after a return statement in `try`. Its own return statement overrides the `return 1`.

For `risky(0)`, an `ArithmeticException` is thrown. The catch block prints `caught` and returns `-1`. The finally block still prints `done`.

For `risky(2)`, no exception is thrown. The calculation is `10 / 2`, so the returned value is `5`. The finally block prints `done` before the value gets back to the caller.

The custom checked exception is `InsufficientFundsException`. It is checked because it extends `Exception`. Checked exceptions are checked by the compiler. Unchecked exceptions extend `RuntimeException` and are usually programming mistakes like bad arithmetic or invalid array indexes.

## NetBeans

Use `File` > `Open Project` in NetBeans and choose this folder. Then click Run.
