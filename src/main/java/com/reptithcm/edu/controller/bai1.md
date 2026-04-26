Code hiện tại:
@Bean
public SpringResourceTemplateResolver templateResolver() {
SpringResourceTemplateResolver resolver = new SpringResourceTemplateResolver();
resolver.setPrefix("/WEB-INF/views");
resolver.setSuffix(".jsp");
resolver.setCharacterEncoding("UTF-8");
return resolver;
}

Sai 1: Prefix sai thư mục
Đang để:
resolver.setPrefix("/WEB-INF/views");
Nhưng đề yêu cầu Thymeleaf đọc ở:
/WEB-INF/templates/
nên đúng phải là:
resolver.setPrefix("/WEB-INF/templates/");

Sai 2: Suffix sai định dạng
Đang để:
resolver.setSuffix(".jsp");
Thymeleaf dùng file:
.html
nên phải sửa:
resolver.setSuffix(".html");

Sai 3 (thường gặp): thiếu TemplateMode
Nên khai báo thêm:
resolver.setTemplateMode("HTML");
để Thymeleaf biết xử lý HTML.

Sai 4 (nâng cao): chưa gắn ApplicationContext
Cần:
resolver.setApplicationContext(applicationContext);
để Spring quản lý template.