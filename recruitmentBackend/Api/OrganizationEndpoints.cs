
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class OrganizationEndpoints
{
    public static IEndpointRouteBuilder MapOrganizationEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/organization").WithTags("Organizations");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);


        group.MapPut("/addToDepartments", AddToDepartments);
        group.MapPut("/removeFromDepartments", RemoveFromDepartments);

        group.MapPut("/addToRecruiters", AddToRecruiters);
        group.MapPut("/removeFromRecruiters", RemoveFromRecruiters);

        group.MapPut("/addToHiringManagers", AddToHiringManagers);
        group.MapPut("/removeFromHiringManagers", RemoveFromHiringManagers);

        group.MapPut("/addToSourcingChannels", AddToSourcingChannels);
        group.MapPut("/removeFromSourcingChannels", RemoveFromSourcingChannels);

        group.MapPut("/addToVendorAgreements", AddToVendorAgreements);
        group.MapPut("/removeFromVendorAgreements", RemoveFromVendorAgreements);

        group.MapPut("/addToJobRequisitions", AddToJobRequisitions);
        group.MapPut("/removeFromJobRequisitions", RemoveFromJobRequisitions);


        return app;
    }

    private static async Task<IResult> Create(
        OrganizationRequest request,
        IOrganizationService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToOrganization(request);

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
        OrganizationRequest request,
        IOrganizationService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToOrganization(request);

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
        IOrganizationService service,
        CancellationToken cancellationToken)
    {

        var organization = await service.Get(identifier, cancellationToken);
        return organization is null ? Results.NotFound() : Results.Ok(organization);
    }


    private static async Task<IResult> GetAll(
        IOrganizationService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(OrganizationResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IOrganizationService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }


    private static async Task<IResult> AddToDepartments(
        MultipleAssociationRequest request,
        IOrganizationService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToDepartments(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromDepartments(
        MultipleAssociationRequest request,
        IOrganizationService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromDepartments(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToRecruiters(
        MultipleAssociationRequest request,
        IOrganizationService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToRecruiters(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromRecruiters(
        MultipleAssociationRequest request,
        IOrganizationService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromRecruiters(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToHiringManagers(
        MultipleAssociationRequest request,
        IOrganizationService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToHiringManagers(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromHiringManagers(
        MultipleAssociationRequest request,
        IOrganizationService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromHiringManagers(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToSourcingChannels(
        MultipleAssociationRequest request,
        IOrganizationService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToSourcingChannels(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromSourcingChannels(
        MultipleAssociationRequest request,
        IOrganizationService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromSourcingChannels(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToVendorAgreements(
        MultipleAssociationRequest request,
        IOrganizationService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToVendorAgreements(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromVendorAgreements(
        MultipleAssociationRequest request,
        IOrganizationService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromVendorAgreements(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToJobRequisitions(
        MultipleAssociationRequest request,
        IOrganizationService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToJobRequisitions(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromJobRequisitions(
        MultipleAssociationRequest request,
        IOrganizationService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromJobRequisitions(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static Organization mapRequestToOrganization(OrganizationRequest request)
    {
        var model = new Organization
        {
            Id = request.Id,
            Name = request.Name,
            LegalName = request.LegalName,
            Website = request.Website,
            Headquarters = request.Headquarters,
        };
        return model;
    }

}
