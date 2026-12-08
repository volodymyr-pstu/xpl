const l: anytype = new list<number>;

test(equals(asList(l), new list<number>), "asList(l) is list<number>");
