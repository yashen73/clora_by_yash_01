(function($) {

    var initSwiper = function(){
        var swiper = new Swiper(".main-swiper",{
            speed: 1500,

                        autoplay: {
                            delay:8000,

                        },

                        pagination: {
                            el: ".swiper-pagination",
                            clickable :true,
                        }
        });


    var brand_swiper = new Swiper(".category-carousel", {
        slidesPerView: 6,
        slidesBetween: 30,
        speed: 500,
        navigation: {
            nextEl: ".category-carousel-next",
            prevEl: ".category-carousel-prev",
        },
        breakpoints: {
            0: {
                slidesPerView: 2,
            },
            768: {
                slidesPerView: 3,
            },
            991: {
                slidesPerView: 4,
            },
            1500: {
                slidesPerView: 6,
            },
        }
    });
}

    initSwiper();
})(jQuery);

document.addEventListener("click", function(event) {
    const clickedInsideWindow = document.getElementById("search-box").contains(event.target);
    let searchbox = document.getElementById("search-box")
    if(searchbox.classList.contains("active") && !clickedInsideWindow) {
        searchbox.classList.toggle("active");
        searchbox.style.display = "none";
    }
});

function Search(){
    const query = document.querySelector(".search-box input").value;
    alert("Searching for: "+query);
}

function viewItem(sku) {
    console.log("request to redirect view item");
        //Redirect with ID
        window.location.href = "/product/" + sku + "/productdetail";
}



fetch("/item/showAllItems")
.then(response => response.json())
.then(data => {

    let productitem = document.getElementById("product-grid");
    let html ="";

    console.log(data)


    data.forEach(item =>{
//<img src="images/product-thumbnails/${item.item_thumbnailimg_name}" class="tab-image">
        html += `
                <div class="col product-item-column" id="product-item-column">
                    <div class="product-item" onclick="viewItem('${item.sku}')">
                        <figure>
                            <a href="#">
                                <span class="add-to-cart-button"><i class="bi bi-cart"></i></span>
                                <img src="images/product-thumbnails/${item.thumbnailImgName}.png" class="tab-image">
                            </a>
                        </figure>
                        <div class="item-content-part">
                            <span class="sku">${item.sku}</span>
                            <div class="desc-box description">${item.name}</div>
                            <span class="discount" id="discount">${item.discount}% off</span>
                            <span class="price">Rs.<span>${item.price}</span>.00</span>
                            <br>
                            <span>
                              <span><i class="bi bi-star-fill partial-star" style="--fill: 40%;">${item.rating}</i></span> |
                              <span>${item.soldcount}+ Sold |</span>
                              <span class="qty">${item.availablePcs}pcs</span>
                            </span>
                            <div class="view-item-area">
                              <div class="p-2">View Item.</div>
                            </div>
                        </div>


                    </div>
                </div>
            `;

    })
    productitem.innerHTML = html;
})


document.addEventListener("DOMContentLoaded", function() {
    const token = localStorage.getItem("jwt");
    const indicator = document.getElementById("login-indicator");

    if(token) {
        indicator.style.display = "block";
    }else {
        indicator.style.display = "none";
    }
});

