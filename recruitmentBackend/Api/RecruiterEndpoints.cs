
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class RecruiterEndpoints
{
    public static IEndpointRouteBuilder MapRecruiterEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/recruiter").WithTags("Recruiters");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignOrganization", AssignOrganization);
        group.MapPut("/unassignOrganization", UnassignOrganization);
        group.MapPut("/assignDepartment", AssignDepartment);
        group.MapPut("/unassignDepartment", UnassignDepartment);

        group.MapPut("/addToManagedRequisitions", AddToManagedRequisitions);
        group.MapPut("/removeFromManagedRequisitions", RemoveFromManagedRequisitions);

        group.MapPut("/addToOwnedApplications", AddToOwnedApplications);
        group.MapPut("/removeFromOwnedApplications", RemoveFromOwnedApplications);

        group.MapPut("/addToCommunications", AddToCommunications);
        group.MapPut("/removeFromCommunications", RemoveFromCommunications);


        return app;
    }

    private static async Task<IResult> Create(
        RecruiterRequest request,
        IRecruiterService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToRecruiter(request);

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
        RecruiterRequest request,
        IRecruiterService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToRecruiter(request);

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
        IRecruiterService service,
        CancellationToken cancellationToken)
    {

        var recruiter = await service.Get(identifier, cancellationToken);
        return recruiter is null ? Results.NotFound() : Results.Ok(recruiter);
    }


    private static async Task<IResult> GetAll(
        IRecruiterService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(RecruiterResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IRecruiterService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignOrganization(
        AssociationRequest request,
        IRecruiterService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignOrganization(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignOrganization(
    AssociationRequest request,
    IRecruiterService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignOrganization(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignDepartment(
        AssociationRequest request,
        IRecruiterService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignDepartment(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignDepartment(
    AssociationRequest request,
    IRecruiterService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignDepartment(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static async Task<IResult> AddToManagedRequisitions(
        MultipleAssociationRequest request,
        IRecruiterService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToManagedRequisitions(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromManagedRequisitions(
        MultipleAssociationRequest request,
        IRecruiterService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromManagedRequisitions(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToOwnedApplications(
        MultipleAssociationRequest request,
        IRecruiterService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToOwnedApplications(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromOwnedApplications(
        MultipleAssociationRequest request,
        IRecruiterService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromOwnedApplications(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToCommunications(
        MultipleAssociationRequest request,
        IRecruiterService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToCommunications(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromCommunications(
        MultipleAssociationRequest request,
        IRecruiterService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromCommunications(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static Recruiter mapRequestToRecruiter(RecruiterRequest request)
    {
        var model = new Recruiter
        {
            Id = request.Id,
            FirstName = request.FirstName,
            LastName = request.LastName,
            Email = request.Email,
            Phone = request.Phone,
            Seniority = request.Seniority,
        };
        return model;
    }

}
