int sum = 0;
list.forEach(x -> sum += x);   // compile error: sum must be effectively final
