(* Test length of a list *)

const l: list<anytype> = new list<number> <- 1 <- 2 <- 3;

test(length(l) == 3, "length(l) equals 3");
