# Deadline

Modify this file to satisfy a submission requirement related to the project
deadline. Please keep this file organized using Markdown. If you click on
this file in your GitHub repository website, then you will see that the
Markdown is transformed into nice-looking HTML.

## Part 1.1: App Description

> Please provide a friendly description of your app, including the
> primary functions available to users of the app. Be sure to describe
> exactly which two APIs you are using and how they relate to your
> custom components.

> **Also, include the GitHub `https` URL to your repository.**

My app is an anime searcher and quote giver. It's honestly kind of basic, but the user can search for an anime and the app will give them that anime's description, rating, number of episodes, and a little poster of the anime. There's also a quote part which generates a random quote and the user has to guess who the character was that said the quote. It is actually a very hard game, I've watched a LOT of anime and even I can't get most of them. The two API's the run that app are Kitsu API and AnimeChan API. Kitsu provided the searchable anime information and AnimeChan provided the data for the itneractive anime quote game. Here's my github link: https://github.com/ss36939/cs1302-api-app

## Part 1.2: APIs

> For each RESTful JSON API that your app uses (at least two are
> required), include an example URL for a typical request made by your
> app as well as an example of a typical response in JSON. If you need
> to include additional notes (e.g., regarding API keys or rate
> limits), then you can do that below the URL/URI. Placeholders for
> this information are provided below. If your app uses more than two
> RESTful JSON APIs, then include them with similar formatting.

### API 1

```

https://kitsu.io/api/edge/anime?filter%5Btext%5D=naruto

```

```json

{
  "data": [
    {
      "id": "11",
      "type": "anime",
      "attributes": {
        "canonicalTitle": "Naruto",
        "averageRating": "80.22",
        "episodeCount": 220,
        "synopsis": "Moments prior to Naruto Uzumaki's birth...",
        "posterImage": {
          "medium": "https://media.kitsu.app/anime/11/poster_image/medium-410cee5d114a5f70d69e795755e8348a.jpeg"
        }
      }
    }
  ]
}

```

> The app uses Kitsu to search for anime and retrieve the title, synopsis, average rating, episode count, and poster image. The actual API response contains additional fields that the app does not need.

### API 2

```
https://api.animechan.io/v1/quotes/random
```

```json


  "status": "success",
  "data": {
    "content": "I'm not sure why I've decided to do this...",
    "anime": {
      "id": 565,
      "name": "Fruits Basket",
      "altName": "Fruits Basket"
    },
    "character": {
      "id": 1193,
      "name": "Sohma Yuki"
    }
  }
}

```

> The app uses AnimeChan to retrieve random quotes. The quote and anime name are shown to the user, while the character name is stored by the app and used to determine whether the user's guess is correct.


## Part 2: New

> What is something new and/or exciting that you learned from working
> on this project?

One thing I learned or rather noticed is how much effort goes into the API requests. Like the network requests are super complicated and when I originally tested an API request directly from the JavaFX thread, the entire application would wait for the request to finish. I even had to scrap one of the API's because the request had issues. I learned how to use Java's HttpClient, HttpRequest, and HttpResponse classes to communicate with an API, then use Gson to convert the JSON response into Java objects that the rest of the program can use. It really goes to show how much goes into the work that people in the actual industry do. When I see my parents work I think that their jobs are easy because they are always in meetings and emailing people, but if they have to manage huge databases of all these codes and API's then it must actually be a lot more work than I orignally thought.

## Part 3: Retrospect

> If you could start the project over from scratch, what do
> you think you might do differently and why?

I think I went in expecting the project to be a lot easier since the other projects were mainly jsut editing and implementing code. So I'd probably do without that cavalier attitude as I basically expecting everything to workout. I originally planned to use the Jikan API alongside AnimeChan and had already started creating classes  for its responses. The Java code itself was fine, but I eventually discovered that Odin could not establish a connection to Jikan's server. I replaced Jikan with Kitsu, which worked correctly from Odin and provided the same kind of anime information that I needed. But it was an annoying hiccup.
