package me.dmddo.springdeveloper.controller;

import lombok.RequiredArgsConstructor;
import me.dmddo.springdeveloper.dao.Article;
import me.dmddo.springdeveloper.dao.User;
import me.dmddo.springdeveloper.dto.ArticleResponse;
import me.dmddo.springdeveloper.dto.ArticleViewResponse;
import me.dmddo.springdeveloper.service.BlogService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RequiredArgsConstructor
@Controller
public class BlogViewController {

    private final BlogService blogService;

    @GetMapping("/article")
    public String getArticles(Model model, @AuthenticationPrincipal User user) {
        List<ArticleResponse> articles =
                blogService.findAll()
                        .stream()
                        .map(ArticleResponse::new)
                        .toList();

        model.addAttribute("articles", articles);
        model.addAttribute("nickname", user.getNickname());

        return "articleList";
    }

    @GetMapping("/articles/{id}")
    public String getArticle(@PathVariable Long id, Model model){
        Article article = blogService.findById(id);
        model.addAttribute("article",new ArticleViewResponse(article));
        return "articles";
    }

    @GetMapping("/new-article/{id}")
    public String getAreticle(@PathVariable Long id, Model model) {
        Article article = blogService.findById(id);
        model.addAttribute("article", new ArticleViewResponse(article));
        return "articles";
    }

    @GetMapping("/new-article")
    public String newArticle(@RequestParam(required = false) Long id, Model model) {
        if (id != null) {
            Article article = blogService.findById(id);
            model.addAttribute("article", new ArticleViewResponse(article));
        } else {
            model.addAttribute("article", new ArticleViewResponse());
        }

        return "newArticle";
    }
}
