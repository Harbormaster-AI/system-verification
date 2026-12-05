
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class HiringManagerEndpoints
{
    public static IEndpointRouteBuilder MapHiringManagerEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/hiringManager").WithTags("HiringManagers");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignOrganization", AssignOrganization);
        group.MapPut("/unassignOrganization", UnassignOrganization);
        group.MapPut("/assignDepartment", AssignDepartment);
        group.MapPut("/unassignDepartment", UnassignDepartment);

        group.MapPut("/addToJobRequisitions", AddToJobRequisitions);
        group.MapPut("/removeFromJobRequisitions", RemoveFromJobRequisitions);


        return app;
    }

    private static async Task<IResult> Create(
        HiringManagerRequest request,
        IHiringManagerService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToHiringManager(request);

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
        HiringManagerRequest request,
        IHiringManagerService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToHiringManager(request);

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
        IHiringManagerService service,
        CancellationToken cancellationToken)
    {

        var hiringManager = await service.Get(identifier, cancellationToken);
        return hiringManager is null ? Results.NotFound() : Results.Ok(hiringManager);
    }


    private static async Task<IResult> GetAll(
        IHiringManagerService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(HiringManagerResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IHiringManagerService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignOrganization(
        AssociationRequest request,
        IHiringManagerService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignOrganization(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignOrganization(
    AssociationRequest request,
    IHiringManagerService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignOrganization(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignDepartment(
        AssociationRequest request,
        IHiringManagerService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignDepartment(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignDepartment(
    AssociationRequest request,
    IHiringManagerService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignDepartment(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static async Task<IResult> AddToJobRequisitions(
        MultipleAssociationRequest request,
        IHiringManagerService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToJobRequisitions(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromJobRequisitions(
        MultipleAssociationRequest request,
        IHiringManagerService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromJobRequisitions(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static HiringManager mapRequestToHiringManager(HiringManagerRequest request)
    {
        var model = new HiringManager
        {
            Id = request.Id,
            FirstName = request.FirstName,
            LastName = request.LastName,
            Title = request.Title,
            Email = request.Email,
            Phone = request.Phone,
        };
        return model;
    }

}
