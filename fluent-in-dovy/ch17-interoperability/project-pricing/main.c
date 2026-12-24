#include <stdio.h>
#include "pricing.h"

int main(void) {
    printf("%lld\n", (long long)pricing_total(1200, 3));
    printf("%lld\n", (long long)pricing_total(1200, 10));
    return 0;
}
