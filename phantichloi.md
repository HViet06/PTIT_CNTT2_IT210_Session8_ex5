1. Thiết kế kiến trúc & logic
Chuyển bảng bạn đưa thành dạng gạch đầu dòng sẽ như sau:

tourCode format

Cách xử lý: @Pattern

adultPrice > 0

Cách xử lý: @Min(1)

childPrice > 0

Cách xử lý: @Min(1)

childPrice ≤ adultPrice

Cách xử lý: Custom class-level

startDate ≥ today

Cách xử lý: Custom field-level

endDate > startDate

Cách xử lý: Custom class-level