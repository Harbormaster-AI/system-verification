
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class DepartmentEndpoints
{
    public static IEndpointRouteBuilder MapDepartmentEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/department").WithTags("Departments");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignOrganization", AssignOrganization);
        group.MapPut("/unassignOrganization", UnassignOrganization);

        group.MapPut("/addToHiringManagers", AddToHiringManagers);
        group.MapPut("/removeFromHiringManagers", RemoveFromHiringManagers);

        group.MapPut("/addToRecruiters", AddToRecruiters);
        group.MapPut("/removeFromRecruiters", RemoveFromRecruiters);

        group.MapPut("/addToEmployees", AddToEmployees);
        group.MapPut("/removeFromEmployees", RemoveFromEmployees);

        group.MapPut("/addToJobRequisitions", AddToJobRequisitions);
        group.MapPut("/removeFromJobRequisitions", RemoveFromJobRequisitions);


        return app;
    }

    private static async Task<IResult> Create(
        DepartmentRequest request,
        IDepartmentService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToDepartment(request);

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
        DepartmentRequest request,
        IDepartmentService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToDepartment(request);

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
        IDepartmentService service,
        CancellationToken cancellationToken)
    {

        var department = await service.Get(identifier, cancellationToken);
        return department is null ? Results.NotFound() : Results.Ok(department);
    }


    private static async Task<IResult> GetAll(
        IDepartmentService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(DepartmentResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IDepartmentService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignOrganization(
        AssociationRequest request,
        IDepartmentService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignOrganization(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignOrganization(
    AssociationRequest request,
    IDepartmentService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignOrganization(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static async Task<IResult> AddToHiringManagers(
        MultipleAssociationRequest request,
        IDepartmentService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToHiringManagers(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromHiringManagers(
        MultipleAssociationRequest request,
        IDepartmentService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromHiringManagers(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToRecruiters(
        MultipleAssociationRequest request,
        IDepartmentService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToRecruiters(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromRecruiters(
        MultipleAssociationRequest request,
        IDepartmentService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromRecruiters(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToEmployees(
        MultipleAssociationRequest request,
        IDepartmentService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToEmployees(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromEmployees(
        MultipleAssociationRequest request,
        IDepartmentService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromEmployees(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToJobRequisitions(
        MultipleAssociationRequest request,
        IDepartmentService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToJobRequisitions(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromJobRequisitions(
        MultipleAssociationRequest request,
        IDepartmentService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromJobRequisitions(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static Department mapRequestToDepartment(DepartmentRequest request)
    {
        var model = new Department
        {
            Id = request.Id,
            Name = request.Name,
            Code = request.Code,
        };
        return model;
    }

}
