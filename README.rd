PHẦN 1:
1. Input / Output
- Tính năng 1: Lọc theo category
Input: category: String
Output: List<Product>

- Tính năng 2: Danh sách bán chạy (Paging + Sort)
Input: page: int, size: int
Output: Page<Product>

- Tính năng 3: API Mobile
Input: không cần filter
Output: List<ProductSummary>
- Tính năng 4: Search động
Input:
name: String (optional)
minPrice: Double (optional)
maxPrice: Double (optional)
Output: List<Product>

2. So sánh Method Query và @Query
Tiêu chí	    Method Query	    @Query
Đơn giản	    Rất dễ	            phải viết JPQL
Linh hoạt	    hạn chế	            rất mạnh
Tối ưu SQL	    phụ thuộc Spring    kiểm soát được
Readability	    cao	                trung bình
Performance	    trung bình	        tốt hơn

3. Luồng xử lý chặn bẫy

- Bẫy giá (min > max)
if (min > max)
-> swap(min, max) hoặc throw error

- Bẫy page âm
if (page < 0)
-> page = 0