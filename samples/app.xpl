var s: struct<name: string, age: number> = new struct<name: string, age: number>;
var x: string = s.age;

(*
const x: number = "abc";
*)

(*
function sum(a: number, b: number): number {
    return a + b;
}

sum(1, 2);
*)

(*
function f(x: number): void {
    const y: number = 2;
    x = 1;
}
*)

(*
use example for function f(): void {
    <# test #>
}
*)