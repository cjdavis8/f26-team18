<#import "../layout.ftlh" as l>

<@l.layout title="PetPal - Customer Dashboard">


<!-- BEGINNING OF BODY -->
<!--body style="background-color:#cfe8cf"-->
    <div class="container" >

        <div class = "black-box">
            <h2> Welcome, ${customer.name()}!</h2>
        </div>

        <!-- UPCOMING BOOKINGS -->
        <h2>Upcoming Bookings</h2>
        <#if upcomingBookings?has_content>
          <#list upcomingBookings as booking>
            <div class="booking-item">
                <div class="session-header">
                    <div>
                        <div class="booking-provider"><b>Provider</b> ${booking.providerName()}</div>
                        <div class="booking-service"><b>Service</b> ${booking.serviceName()}</div>
                        <div class="booking-pet"><b>Pet</b> ${booking.petName()}</div>
                    </div>
                </div>
                <div class="session-details">
                    <div class="detail-item"><span class="detail-label"><b>Start Date &amp; Time:</b></span> ${booking.startTimeDisplay()}</div>
                    <div class="detail-item"><span class="detail-label"><b>End Date &amp; Time:</b></span> ${booking.endTimeDisplay()}</div>
                    <div class="detail-item"><span class="detail-label"><b>Price</b></span> ${booking.servicePrice()!"Price Undefined"}</div>
                </div>
                <div style="display: flex; gap: 1rem; margin-top: 1rem;">
                    <form action="/customer/bookings/${booking.id()?c}/cancel" method="post" onsubmit="return confirm('Cancel this booking?');">
                        <button type="submit" class="btn btn-danger" style="color: white; border-color: var(--danger-color);">Cancel Booking</button>
                    </form>
                </div>
            </div>
          </#list>
        <#else>
          <p class="text-muted">You have no upcoming bookings.</p>
        </#if>

        <!-- COMPLETED BOOKINGS -->
        <h2 style="margin-top: 2rem;">Completed Bookings</h2>
        <#if completedBookings?has_content>
          <#list completedBookings as booking>
            <div class="booking-item">
                <div class="session-header">
                    <div>
                        <div class="booking-provider"><b>Provider</b> ${booking.providerName()}</div>
                        <div class="booking-service"><b>Service</b> ${booking.serviceName()}</div>
                        <div class="booking-pet"><b>Pet</b> ${booking.petName()}</div>
                    </div>
                </div>
                <div class="session-details">
                    <div class="detail-item"><span class="detail-label"><b>Start Date &amp; Time:</b></span> ${booking.startTimeDisplay()}</div>
                    <div class="detail-item"><span class="detail-label"><b>End Date &amp; Time:</b></span> ${booking.endTimeDisplay()}</div>
                    <div class="detail-item"><span class="detail-label"><b>Price</b></span> ${booking.servicePrice()!"Price Undefined"}</div>
                </div>
                <div style="display: flex; gap: 1rem; margin-top: 1rem;">
                    <#if booking.reviewed()>
                        <a class="btn btn-light" href="/customer/bookings/${booking.id()?c}/review">View / Edit Review</a>
                    <#else>
                        <a class="btn btn-success" href="/customer/bookings/${booking.id()?c}/review">Leave a Review</a>
                    </#if>
                </div>
            </div>
          </#list>
        <#else>
          <p class="text-muted">You have no completed bookings.</p>
        </#if>

        <p style="font-size: xx-large; text-align: center; font-weight: bold;">Find Services</p>

        <!-- PROVIDERS -->
        <div class="row g-4 my-3">
          <#if providers?has_content>
            <#list providers as provider>
              <div class="col-md-6">
                <div class="card p-3 shadow-sm d-flex flex-row align-items-center">
                  <img src="${provider.pfpImageUrl!'https://i.imgur.com/WQewwZe.png'}" alt="${provider.name!'Provider'}" class="rounded-circle me-3" style="width: 80px; height: 80px; object-fit: cover;">
                  <div>
                    <h3 class="h5 mb-1">${provider.name!''}</h3>
                    <p class="text-muted small mb-2">
                      <#if provider.businessName?has_content>${provider.businessName} &bull; </#if>${provider.location!'Location unavailable'}
                    </p>
                    <p class="small mb-3">${provider.aboutMe!'Professional pet care provider ready to help your furry friend!'}</p>
                    <a href="/customer/providers/${provider.id?c}" class="btn btn-sm btn-outline-success">View Provider</a>
                    <a href="/customer/providers/${provider.id?c}/book" class="btn btn-sm btn-success">Book Service</a>
                  </div>
                </div>
              </div>
            </#list>
          <#else>
            <div class="col-12 text-center text-muted py-4">
              <p>No providers are currently registered. Check back soon!</p>
            </div>
          </#if>
        </div>



<!--/body-->
<!-- END OF BODY -->

<!-- SET BACKGROUND COLOR -->
<style>
    body {
        background-color: #C2E5D3;
        margin: 0;
    }
</style>
</@l.layout>