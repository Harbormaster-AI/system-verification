
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class AgencyRecruiterEndpoints
{
    public static IEndpointRouteBuilder MapAgencyRecruiterEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/agencyRecruiter").WithTags("AgencyRecruiters");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignAgency", AssignAgency);
        group.MapPut("/unassignAgency", UnassignAgency);

        group.MapPut("/addToSubmittedApplications", AddToSubmittedApplications);
        group.MapPut("/removeFromSubmittedApplications", RemoveFromSubmittedApplications);

        group.MapPut("/addToReferrals", AddToReferrals);
        group.MapPut("/removeFromReferrals", RemoveFromReferrals);


        return app;
    }

    private static async Task<IResult> Create(
        AgencyRecruiterRequest request,
        IAgencyRecruiterService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToAgencyRecruiter(request);

        try
        {
            await service.Create(model, cancellationToken);
        }
        catch (InvalidOperationException ex)
        {
            return Results.BadRequest(new { error = ex.Message });
        }

        return Results.NoContent();
    }

    private static async Task<IResult> Update(
        AgencyRecruiterRequest request,
        IAgencyRecruiterService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToAgencyRecruiter(request);

        try
        {
            var updated = await service.Update(model, cancellationToken);
            return updated ? Results.NoContent() : Results.NotFound();
        }
        catch (InvalidOperationException ex)
        {
            return Results.BadRequest(new { error = ex.Message });
        }
    }


    private static async Task<IResult> Get(
        IdentifierRequest identifier,
        IAgencyRecruiterService service,
        CancellationToken cancellationToken)
    {

        var agencyRecruiter = await service.Get(identifier, cancellationToken);
        return agencyRecruiter is null ? Results.NotFound() : Results.Ok(agencyRecruiter);
    }


    private static async Task<IResult> GetAll(
        IAgencyRecruiterService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(AgencyRecruiterResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IAgencyRecruiterService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignAgency(
        AssociationRequest request,
        IAgencyRecruiterService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignAgency(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignAgency(
    AssociationRequest request,
    IAgencyRecruiterService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignAgency(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static async Task<IResult> AddToSubmittedApplications(
        MultipleAssociationRequest request,
        IAgencyRecruiterService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToSubmittedApplications(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromSubmittedApplications(
        MultipleAssociationRequest request,
        IAgencyRecruiterService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromSubmittedApplications(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToReferrals(
        MultipleAssociationRequest request,
        IAgencyRecruiterService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToReferrals(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromReferrals(
        MultipleAssociationRequest request,
        IAgencyRecruiterService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromReferrals(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static AgencyRecruiter mapRequestToAgencyRecruiter(AgencyRecruiterRequest request)
    {
        var model = new AgencyRecruiter
        {
            Id = request.Id,
            FirstName = request.FirstName,
            LastName = request.LastName,
            Email = request.Email,
            Phone = request.Phone,
        };
        return model;
    }

}
