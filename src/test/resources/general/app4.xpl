(* Test static scope *)

const x: number = 10;

function foo(): number {
    return x;
}

function bar(): number {
    const x: number = 20;
    return foo();
}

test(bar() == 10, "bar equals 10");
