(* Sum of all items in a list *)

function sum(l: list<number>): number {
    var result: number = 0;
    var i: number = 0;
    const lenList: number = length(l);

    while (i < lenList) {
        result = result + l[i];
        i = i + 1;
    }

    return result;
}

test(sum(new list<number> <- 1 <- 2 <- 3 <- 4 <- 5) == 15, "sum returns 15");
