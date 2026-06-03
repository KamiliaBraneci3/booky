document.querySelectorAll('.btn-basket').forEach(btn => {
       btn.addEventListener('click', function (event) {

               const id = btn.getAttribute('data-book-id');
               console.log("adding to basket : ", id)
               if(id) addItem(id)

            })
});

function addItem(bookId){
        const csrfToken = document.querySelector('meta[name="_csrf"]').getAttribute("content");
        const csrfHeader = document.querySelector('meta[name="_csrf_header"]').getAttribute("content");

         fetch("/basket/add-item", {
                        method: "POST",
                        headers: {
                            "Content-Type": "application/x-www-form-urlencoded",
                            [csrfHeader]: csrfToken
                        },
                        body: `book-id=${encodeURIComponent(bookId)}`,
                    })
                        .then(response => console.log(response))
                        .catch(error => console.error("Error adding item:", error));
                }



document.querySelectorAll('.bi-trash').forEach(btn => {
       btn.addEventListener('click', function (event) {

               const itemId = btn.getAttribute('data-item-id');
               const basketId = btn.getAttribute('data-basket-id');
               const rowId = btn.getAttribute('data-row-id');
               console.log("removing item : ", itemId, "from", basketId)

               if(basketId && itemId ) removeItem(itemId, basketId, rowId)

            })
});

function removeItem(itemId, basketId, rowId){
        const csrfToken = document.querySelector('meta[name="_csrf"]').getAttribute("content");
        const csrfHeader = document.querySelector('meta[name="_csrf_header"]').getAttribute("content");

         fetch("/basket/remove-item", {
                        method: "POST",
                        headers: {
                            "Content-Type": "application/x-www-form-urlencoded",
                            [csrfHeader]: csrfToken
                        },
                        body: `item-id=${encodeURIComponent(itemId)}&basket-id=${encodeURIComponent(basketId)}`,
                    })
                        .then(response => removeFromDom(rowId))
                        .catch(error => console.error("Error adding item:", error));
         }


function removeFromDom(elementId){
    let e = document.getElementById(elementId)
    e.parentNode.removeChild(e)
}


document.querySelectorAll('.btn-remove-book').forEach(btn => {
       btn.addEventListener('click', function (event) {
               const id = btn.getAttribute('data-book-id');
               const rowId = btn.getAttribute('data-row-id');
               console.log("will remove to basket : ", id, rowId)
               if(id) {
                    removeBook(id, rowId);
               }


            })
});

function removeBook(bookId, rowId){
        const csrfToken = document.querySelector('meta[name="_csrf"]').getAttribute("content");
        const csrfHeader = document.querySelector('meta[name="_csrf_header"]').getAttribute("content");
         fetch("/book/delete-book", {
                        method: "POST",
                        headers: {
                            "Content-Type": "application/x-www-form-urlencoded",
                            [csrfHeader]: csrfToken
                        },
                        body: `book-id=${encodeURIComponent(bookId)}`,
                    })
                        .then(response => removeFromDom(rowId))
                        .catch(error => console.error("Error adding item:", error));
                }