(*
function f(k: number): number {
    const y: number = 4;
    return k + y;
}
*)

var user: struct<name: string, age: number> = new struct<name: string, age: number>;
user.name = "Bob";
user.age = 20;
println(user.name);
println(user.age);

(*
var w: number = 2;
w = w + 3 + x;

println(w);
println("Hello!");
*)
