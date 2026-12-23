var limit = 100;
var big = orders.Where(o => o.Total > limit);
limit = 500;
Console.WriteLine(big.Count());   // 1
