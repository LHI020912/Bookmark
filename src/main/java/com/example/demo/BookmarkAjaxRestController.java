package com.example.demo;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class BookmarkAjaxRestController {
	private List<Bookmark> bookmarks = new ArrayList<>();
	
	@RequestMapping(method = RequestMethod.POST, path = "/bookmark")
	public String registerBookmark(@RequestBody Bookmark bookmark) {
		bookmarks.add(bookmark);
		return "registered";
	}
	
	@RequestMapping(method = RequestMethod.GET, path="/bookmarks")
	public List<Bookmark> getBookmarks() {
		return bookmarks;
	}

	@RequestMapping(method = RequestMethod.PUT, path="/bookmark/{index}")
	public String updateBookmark(@PathVariable int index, @RequestBody Bookmark bookmark) {
		if(index >= 0 && index < bookmarks.size()) {
			bookmarks.set(index, bookmark);//해당 인덱스 교체
			return "update";
		}
		return "fail";
	}
	
	@RequestMapping(method = RequestMethod.DELETE, path="/bookmark/{index}")
	public String deleteBookmark(@PathVariable int index) {
		if(index >= 0 && index<bookmarks.size()) {
			bookmarks.remove(index);
			return "deleted";
		}
		return "fail";
	}
}
