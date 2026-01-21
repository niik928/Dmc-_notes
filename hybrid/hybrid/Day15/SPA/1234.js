 function GoTo(page) {
        var refToRootDiv = document.getElementById("root");
        var content = ``;

        switch (page) {
          case "home":
            content = home();
            break;
          case "about":
            content = about();
            break;
          case "contact":
            content = contact();
            break;
          default:
            content = `<h1>Resource not found</h1>`;
            break;
        }

        refToRootDiv.innerHTML = content;
      }

function about() {
        return `<h1>THis is about us!</h1>`;
      }
 function contact() {
        return `<h1>Contact Us Here</h1>`;
      }
function home() {
  return `<h1>Welcome to Home UI</h1>`;
}

 GoTo("home");
