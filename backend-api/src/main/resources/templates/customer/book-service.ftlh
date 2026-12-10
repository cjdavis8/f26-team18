<#import "../layout.ftlh" as l>

<@l.layout title="PetPal - Book a Service">

<section class="section" style="background: #4c824c; padding:1rem; margin:2rem;">
      <div class="container">
        <h1 style="font-size: 2rem; font-weight: 700;">Book a Service</h1>
        <p class="text-muted">with ${provider.name()}<#if provider.businessName?has_content> (${provider.businessName})</#if></p>
      </div>
    </section>

    <section class="section" style="padding: 1rem;">
        <div class="container" style="max-width: 800px; max-height:fit-content;">
        <div class="card" style="padding:1rem">

            <#if error??>
              <div class="alert alert-danger" role="alert">${error}</div>
            </#if>

            <#assign canBook = services?has_content && timeslots?has_content && pets?has_content>

            <#if !services?has_content>
              <p class="text-muted">This provider hasn't listed any bookable services yet.</p>
            </#if>
            <#if !timeslots?has_content>
              <p class="text-muted">This provider has no available timeslots right now. Please check back later.</p>
            </#if>
            <#if !pets?has_content>
              <p class="text-muted">You need to add a pet before booking. <a href="/customer/add-pet">Add a pet</a></p>
            </#if>

            <form action="/customer/providers/${provider.id?c}/book" method="post">

                <div class="mb-3">
                    <label for="serviceEntityId">Service</label>
                    <select id="serviceEntityId" name="serviceEntityId" required>
                        <option value="">Select a service...</option>
                        <#list services as service>
                          <option value="${service.id?c}">${service.title!"Service"}<#if service.price??> - $${service.price?string["0.00"]}</#if></option>
                        </#list>
                    </select>
                </div>

                <div class="mb-3">
                    <label for="timeslotId">Date &amp; Time</label>
                    <select id="timeslotId" name="timeslotId" required>
                        <option value="">Select a timeslot...</option>
                        <#list timeslots as slot>
                          <option value="${slot.id()?c}">${slot.label()}</option>
                        </#list>
                    </select>
                </div>

                <div class="mb-3">
                    <label for="petId">Pet</label>
                    <select id="petId" name="petId" required>
                        <option value="">Select a pet...</option>
                        <#list pets as pet>
                          <option value="${pet.id?c}">${pet.name}</option>
                        </#list>
                    </select>
                </div>

                    <!-- Submit / cancel Buttons -->
                <div class="mb-3">
                    <button class="btn btn-primary" type="submit"<#if !canBook> disabled</#if>>Confirm Booking</button>
                    <a class="btn btn-outline" href="/customer/dashboard">Cancel</a>
                </div>

            </form>
            </div>
        </div>
    </section>

</@l.layout>
