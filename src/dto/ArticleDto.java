package dto;

import java.util.List;

public class ArticleDto {
private Long id;
String name;
String title;
String content;


    public ArticleDto(Long id, String name, String title, String content){
    this.id = id;
    this.name = name;
    this.title = title;
    this.content = content;
}
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }


}
