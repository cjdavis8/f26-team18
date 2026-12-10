<#import "../layout.ftlh" as layout/>

<@layout.layout title="Provider Appointments - PetPal">
    <div class="container py-4">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <div>
                <h1 class="h3 mb-1">Lined-Up Appointments</h1>
                <p class="text-muted mb-0">
                    Provider: ${provider.name!provider.email!"Service Provider"}
                </p>
            </div>
            <a href="/provider/dashboard" class="btn btn-outline-secondary">Back to Dashboard</a>
        </div>

        <#if message??>
            <div class="alert alert-success" role="alert">${message}</div>
        </#if>
        <#if error??>
            <div class="alert alert-danger" role="alert">${error}</div>
        </#if>

        <#if appointments?size == 0>
            <div class="card">
                <div class="card-body text-center py-5">
                    <p class="mb-0 text-muted">No appointments are lined up for your services yet.</p>
                </div>
            </div>
        <#else>
            <div class="card shadow-sm">
                <div class="table-responsive">
                    <table class="table table-hover align-middle mb-0">
                        <thead class="table-light">
                            <tr>
                                <th>#</th>
                                <th>Service</th>
                                <th>Pet</th>
                                <th>Customer</th>
                                <th>Timeslot</th>
                                <th>Status</th>
                                <th class="text-end">Action</th>
                            </tr>
                        </thead>
                        <tbody>
                            <#list appointments as appt>
                                <tr>
                                    <td>${appt.id()}</td>
                                    <td>${appt.serviceName()!appt.serviceEntityId()!""}</td>
                                    <td>${appt.petName()!appt.petId()!""}</td>
                                    <td>${appt.customerName()!appt.customerId()!""}</td>
                                    <td>
                                        <#if appt.startTime()??>
                                            ${appt.startTime()}
                                            <#if appt.endTime()??> &ndash; ${appt.endTime()}</#if>
                                        <#else>
                                            <span class="text-muted">No timeslot</span>
                                        </#if>
                                    </td>
                                    <td>
                                        <#assign statusVal = (appt.status()!"")?upper_case>
                                        <#if statusVal == "BOOKED">
                                            <span class="badge bg-primary">${statusVal}</span>
                                        <#elseif statusVal == "COMPLETED">
                                            <span class="badge bg-success">${statusVal}</span>
                                        <#elseif statusVal == "CANCELLED">
                                            <span class="badge bg-secondary">${statusVal}</span>
                                        <#else>
                                            <span class="badge bg-info text-dark">${statusVal}</span>
                                        </#if>
                                    </td>
                                    <td class="text-end">
                                        <#if statusVal == "BOOKED">
                                            <form action="/provider/appointments/${appt.id()}/complete" method="post" class="d-inline">
                                                <button type="submit" class="btn btn-sm btn-success">Complete</button>
                                            </form>
                                        </#if>
                                    </td>
                                </tr>
                            </#list>
                        </tbody>
                    </table>
                </div>
            </div>
        </#if>
    </div>
</@layout.layout>